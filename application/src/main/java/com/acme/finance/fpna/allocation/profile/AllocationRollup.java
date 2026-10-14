package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.text.Text;

/** One allocation rollup, with what the planners need to act on it. */
public final class AllocationRollup {
    private final String code;
    private final String name;
    private final double rate;
    private final String fiscalPeriod;
    private final String category;
    private final int graceDays;
    private final double taxRate;
    private AllocationRollupStatus status;

    public AllocationRollup(
            String code,
            String name,
            double rate,
            String fiscalPeriod,
            String category,
            int graceDays,
            double taxRate,
            AllocationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.fiscalPeriod = fiscalPeriod;
        this.category = category;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCategory() {
        return category;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public AllocationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationRollupStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AllocationRollupStatus.REVOKED;
            }
            case REVOKED -> {
                return next == AllocationRollupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedTotal() {
        return Math.round((rate - (double) graceDays) * 100.0) / 100.0;
    }

    public AllocationRollup copy() {
        return new AllocationRollup(code, name, rate, fiscalPeriod, category, graceDays, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
