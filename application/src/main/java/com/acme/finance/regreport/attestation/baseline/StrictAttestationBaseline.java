package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;

/** A strict attestation baseline. Its code is unique within a tenant. */
public final class StrictAttestationBaseline {
    private String code;
    private final String label;
    private final double weight;
    private final double ceiling;
    private final String unit;
    private String name;
    private final int retries;
    private final double minimum;
    private final int batchSize;
    private StrictAttestationBaselineStatus status;

    public StrictAttestationBaseline(
            String code,
            String label,
            double weight,
            double ceiling,
            String unit,
            String name,
            int retries,
            double minimum,
            int batchSize,
            StrictAttestationBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.ceiling = ceiling;
        this.unit = unit;
        this.name = name;
        this.retries = retries;
        this.minimum = minimum;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public StrictAttestationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAttestationBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictAttestationBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictAttestationBaselineStatus.WARMING || next == StrictAttestationBaselineStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == StrictAttestationBaselineStatus.DRAINING;
            }
            case DRAINING -> {
                return next == StrictAttestationBaselineStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictAttestationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict attestation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict attestation baseline", code);
    }

    public double weightedValue() {
        return Math.round((weight - minimum) * 100.0) / 100.0;
    }

    public StrictAttestationBaseline copy() {
        return new StrictAttestationBaseline(
                code,
                label,
                weight,
                ceiling,
                unit,
                name,
                retries,
                minimum,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
