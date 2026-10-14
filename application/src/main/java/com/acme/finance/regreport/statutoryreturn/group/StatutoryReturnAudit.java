package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.text.Text;

/** A statutory return audit as the statutory return team keeps it. */
public final class StatutoryReturnAudit {
    private final String code;
    private final String title;
    private final String country;
    private final double interestRate;
    private final double cost;
    private final int limit;
    private final double rate;
    private final boolean active;
    private final double score;
    private StatutoryReturnAuditStatus status;

    public StatutoryReturnAudit(
            String code,
            String title,
            String country,
            double interestRate,
            double cost,
            int limit,
            double rate,
            boolean active,
            double score,
            StatutoryReturnAuditStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.interestRate = interestRate;
        this.cost = cost;
        this.limit = limit;
        this.rate = rate;
        this.active = active;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getCost() {
        return cost;
    }

    public int getLimit() {
        return limit;
    }

    public double getRate() {
        return rate;
    }

    public boolean isActive() {
        return active;
    }

    public double getScore() {
        return score;
    }

    public StatutoryReturnAuditStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnAuditStatus status) {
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

    public boolean canMoveTo(StatutoryReturnAuditStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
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
                return next == StatutoryReturnAuditStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "statutory return audit", code);
    }

    public double projectedVolume() {
        return Math.round((interestRate - cost) * 100.0) / 100.0;
    }

    public StatutoryReturnAudit copy() {
        return new StatutoryReturnAudit(code, title, country, interestRate, cost, limit, rate, active, score, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
