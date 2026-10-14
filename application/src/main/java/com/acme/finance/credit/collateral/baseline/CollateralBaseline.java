package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a collateral baseline and its current status. */
public final class CollateralBaseline {
    private String code;
    private String label;
    private final int limit;
    private String externalRef;
    private final double weight;
    private final String notes;
    private final String costCenter;
    private int endsAt;
    private final String checksum;
    private CollateralBaselineStatus status;

    public CollateralBaseline(
            String code,
            String label,
            int limit,
            String externalRef,
            double weight,
            String notes,
            String costCenter,
            int endsAt,
            String checksum,
            CollateralBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.externalRef = externalRef;
        this.weight = weight;
        this.notes = notes;
        this.costCenter = costCenter;
        this.endsAt = endsAt;
        this.checksum = checksum;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLimit() {
        return limit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public String getNotes() {
        return notes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public CollateralBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralBaselineStatus status) {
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

    public boolean canMoveTo(CollateralBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CollateralBaselineStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CollateralBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netLoad() {
        return Math.round((weight - (double) limit) * 100.0) / 100.0;
    }

    public CollateralBaseline copy() {
        return new CollateralBaseline(
                code,
                label,
                limit,
                externalRef,
                weight,
                notes,
                costCenter,
                endsAt,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
