# Les commandes à utiliser :

### 1.Identifier le nombres de DANGER par villes.

```bash
awk '$3 == "DANGER"' surveillance.log
```

### 2. Identifier chaques zones impactées.

```bash
awk '$3 == "DANGER" {print $2}' surveillance.log | sort -u
```

### 3. Mesurer l'ampleur, nombre d'ouvertures par zones.

```bash
grep 'OUVERTURE' surveillance.log | cut -d ' ' -f2 | sort | uniq -c | sort -nr
```

### 4. Première et dernière ouverture :

```bash
sort surveillance.log | tail -n 1
sort surveillance.log | head -n 1
```

### 5. Zones les plus actives/instables.

```bash
awk '{print $2}' logs.txt | sort | uniq -c | sort -nr
```