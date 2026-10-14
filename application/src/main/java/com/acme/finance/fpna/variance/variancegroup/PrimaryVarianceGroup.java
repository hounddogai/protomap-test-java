package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.text.Text;

/** The record of a primary variance group and its current status. */
public final class PrimaryVarianceGroup {
    private String code;
    private String title;
    private double cost;
    private final String segment;
    private final String unit;
    private int updatedAt;
    private final int expiresAt;
    private final String fiscalPeriod;
    private final String externalRef;
    private PrimaryVarianceGroupStatus status;

    public PrimaryVarianceGroup(
            String code,
            String title,
            double cost,
            String segment,
            String unit,
            int updatedAt,
            int expiresAt,
            String fiscalPeriod,
            String externalRef,
            PrimaryVarianceGroupStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.segment = segment;
        this.unit = unit;
        this.updatedAt = updatedAt;
        this.expiresAt = expiresAt;
        this.fiscalPeriod = fiscalPeriod;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getSegment() {
        return segment;
    }

    public String getUnit() {
        return unit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PrimaryVarianceGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVarianceGroupStatus status) {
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

    public boolean canMoveTo(PrimaryVarianceGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PrimaryVarianceGroupStatus.READY || next == PrimaryVarianceGroupStatus.STOPPED;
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
                return next == PrimaryVarianceGroupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryVarianceGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary variance group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary variance group", code);
    }

    public double effectiveValue() {
        return Math.round((cost - (double) expiresAt) * 100.0) / 100.0;
    }

    public PrimaryVarianceGroup copy() {
        return new PrimaryVarianceGroup(
                code,
                title,
                cost,
                segment,
                unit,
                updatedAt,
                expiresAt,
                fiscalPeriod,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
