package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.text.Text;

/** A sweep variance as the sweep team keeps it. */
public final class SweepVariance {
    private final String code;
    private String name;
    private final String channel;
    private final int retries;
    private double principal;
    private final String entityCode;
    private final String fiscalPeriod;
    private final double budget;
    private SweepVarianceStatus status;

    public SweepVariance(
            String code,
            String name,
            String channel,
            int retries,
            double principal,
            String entityCode,
            String fiscalPeriod,
            double budget,
            SweepVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.retries = retries;
        this.principal = principal;
        this.entityCode = entityCode;
        this.fiscalPeriod = fiscalPeriod;
        this.budget = budget;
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

    public String getChannel() {
        return channel;
    }

    public int getRetries() {
        return retries;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getBudget() {
        return budget;
    }

    public SweepVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(SweepVarianceStatus status) {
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

    public boolean canMoveTo(SweepVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == SweepVarianceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SweepVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round((principal - (double) retries) * 100.0) / 100.0;
    }

    public SweepVariance copy() {
        return new SweepVariance(code, name, channel, retries, principal, entityCode, fiscalPeriod, budget, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
