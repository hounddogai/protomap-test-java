package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.text.Text;

/** The record of a filing variance and its current status. */
public final class FilingVariance {
    private String code;
    private final String name;
    private final int graceDays;
    private String contactEmail;
    private final boolean active;
    private final int tenorDays;
    private int limit;
    private double budget;
    private int startsAt;
    private FilingVarianceStatus status;

    public FilingVariance(
            String code,
            String name,
            int graceDays,
            String contactEmail,
            boolean active,
            int tenorDays,
            int limit,
            double budget,
            int startsAt,
            FilingVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.contactEmail = contactEmail;
        this.active = active;
        this.tenorDays = tenorDays;
        this.limit = limit;
        this.budget = budget;
        this.startsAt = startsAt;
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

    public int getGraceDays() {
        return graceDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public boolean isActive() {
        return active;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public FilingVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(FilingVarianceStatus status) {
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

    public boolean canMoveTo(FilingVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netValue() {
        return Math.round(((double) startsAt + (double) graceDays) * 100.0) / 100.0;
    }

    public FilingVariance copy() {
        return new FilingVariance(
                code,
                name,
                graceDays,
                contactEmail,
                active,
                tenorDays,
                limit,
                budget,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
