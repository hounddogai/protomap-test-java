package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;

/** A accrual quota. Its code is unique within a tenant. */
public final class AccrualQuota {
    private String code;
    private final String label;
    private final boolean approved;
    private int retries;
    private String region;
    private final double fxRate;
    private double threshold;
    private final double minimum;
    private AccrualQuotaStatus status;

    public AccrualQuota(
            String code,
            String label,
            boolean approved,
            int retries,
            String region,
            double fxRate,
            double threshold,
            double minimum,
            AccrualQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.retries = retries;
        this.region = region;
        this.fxRate = fxRate;
        this.threshold = threshold;
        this.minimum = minimum;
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

    public boolean isApproved() {
        return approved;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public AccrualQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AccrualQuotaStatus.REJECTED || next == AccrualQuotaStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AccrualQuotaStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AccrualQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) retries + fxRate) * 100.0) / 100.0;
    }

    public AccrualQuota copy() {
        return new AccrualQuota(code, label, approved, retries, region, fxRate, threshold, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
