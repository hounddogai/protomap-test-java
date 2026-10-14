package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;

/** A tiered tax return policy as the tax return team keeps it. */
public final class TieredTaxReturnPolicy {
    private String code;
    private final String label;
    private final double taxRate;
    private int limit;
    private int endsAt;
    private final boolean archived;
    private TieredTaxReturnPolicyStatus status;

    public TieredTaxReturnPolicy(
            String code,
            String label,
            double taxRate,
            int limit,
            int endsAt,
            boolean archived,
            TieredTaxReturnPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.limit = limit;
        this.endsAt = endsAt;
        this.archived = archived;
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

    public double getTaxRate() {
        return taxRate;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public TieredTaxReturnPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(TieredTaxReturnPolicyStatus status) {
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

    public boolean canMoveTo(TieredTaxReturnPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == TieredTaxReturnPolicyStatus.RESOLVED || next == TieredTaxReturnPolicyStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredTaxReturnPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered tax return policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round((taxRate + (double) endsAt) * 100.0) / 100.0;
    }

    public TieredTaxReturnPolicy copy() {
        return new TieredTaxReturnPolicy(code, label, taxRate, limit, endsAt, archived, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
