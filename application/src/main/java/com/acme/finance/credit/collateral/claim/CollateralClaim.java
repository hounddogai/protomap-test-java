package com.acme.finance.credit.collateral.claim;

import com.acme.finance.kit.text.Text;

/** The record of a collateral claim and its current status. */
public final class CollateralClaim {
    private String code;
    private String name;
    private final double ceiling;
    private final int batchSize;
    private String costCenter;
    private final int attempts;
    private String label;
    private final double minimum;
    private CollateralClaimStatus status;

    public CollateralClaim(
            String code,
            String name,
            double ceiling,
            int batchSize,
            String costCenter,
            int attempts,
            String label,
            double minimum,
            CollateralClaimStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.batchSize = batchSize;
        this.costCenter = costCenter;
        this.attempts = attempts;
        this.label = label;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMinimum() {
        return minimum;
    }

    public CollateralClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralClaimStatus status) {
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

    public boolean canMoveTo(CollateralClaimStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "collateral claim", code);
    }

    public double effectiveVolume() {
        return Math.round((ceiling + minimum) * 100.0) / 100.0;
    }

    public CollateralClaim copy() {
        return new CollateralClaim(code, name, ceiling, batchSize, costCenter, attempts, label, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
