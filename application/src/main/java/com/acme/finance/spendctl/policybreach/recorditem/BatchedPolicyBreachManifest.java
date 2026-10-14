package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.text.Text;

/** One batched policy breach manifest, with what the planners need to act on it. */
public final class BatchedPolicyBreachManifest {
    private final String code;
    private String name;
    private final String source;
    private double weight;
    private final int retries;
    private final double maximum;
    private final int batchSize;
    private final double taxRate;
    private String timezone;
    private final String currency;
    private final String notes;
    private BatchedPolicyBreachManifestStatus status;

    public BatchedPolicyBreachManifest(
            String code,
            String name,
            String source,
            double weight,
            int retries,
            double maximum,
            int batchSize,
            double taxRate,
            String timezone,
            String currency,
            String notes,
            BatchedPolicyBreachManifestStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.weight = weight;
        this.retries = retries;
        this.maximum = maximum;
        this.batchSize = batchSize;
        this.taxRate = taxRate;
        this.timezone = timezone;
        this.currency = currency;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getRetries() {
        return retries;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getCurrency() {
        return currency;
    }

    public String getNotes() {
        return notes;
    }

    public BatchedPolicyBreachManifestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPolicyBreachManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedPolicyBreachManifestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BatchedPolicyBreachManifestStatus.IN_REVIEW || next == BatchedPolicyBreachManifestStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == BatchedPolicyBreachManifestStatus.REOPENED || next == BatchedPolicyBreachManifestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == BatchedPolicyBreachManifestStatus.REOPENED;
            }
            case REOPENED -> {
                return next == BatchedPolicyBreachManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(BatchedPolicyBreachManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched policy breach manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched policy breach manifest", code);
    }

    public double effectiveTotal() {
        return Math.round((weight - taxRate) * 100.0) / 100.0;
    }

    public BatchedPolicyBreachManifest copy() {
        return new BatchedPolicyBreachManifest(
                code,
                name,
                source,
                weight,
                retries,
                maximum,
                batchSize,
                taxRate,
                timezone,
                currency,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
