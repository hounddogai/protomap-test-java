package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;

/** A amortization cycle as the amortization team keeps it. */
public final class AmortizationCycle {
    private final String code;
    private final String name;
    private final String region;
    private final double cost;
    private int expiresAt;
    private final int limit;
    private AmortizationCycleStatus status;

    public AmortizationCycle(
            String code,
            String name,
            String region,
            double cost,
            int expiresAt,
            int limit,
            AmortizationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.cost = cost;
        this.expiresAt = expiresAt;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public double getCost() {
        return cost;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getLimit() {
        return limit;
    }

    public AmortizationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationCycleStatus status) {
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

    public boolean canMoveTo(AmortizationCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round((cost - (double) expiresAt) * 100.0) / 100.0;
    }

    public AmortizationCycle copy() {
        return new AmortizationCycle(code, name, region, cost, expiresAt, limit, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
