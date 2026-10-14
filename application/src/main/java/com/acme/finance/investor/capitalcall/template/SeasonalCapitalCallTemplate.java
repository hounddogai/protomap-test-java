package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal capital call template and its current status. */
public final class SeasonalCapitalCallTemplate {
    private final String code;
    private final String name;
    private String glAccount;
    private final double minimum;
    private final int tenorDays;
    private final double amount;
    private String country;
    private final boolean pinned;
    private SeasonalCapitalCallTemplateStatus status;

    public SeasonalCapitalCallTemplate(
            String code,
            String name,
            String glAccount,
            double minimum,
            int tenorDays,
            double amount,
            String country,
            boolean pinned,
            SeasonalCapitalCallTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.minimum = minimum;
        this.tenorDays = tenorDays;
        this.amount = amount;
        this.country = country;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getAmount() {
        return amount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SeasonalCapitalCallTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCapitalCallTemplateStatus status) {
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

    public boolean canMoveTo(SeasonalCapitalCallTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalCapitalCallTemplateStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == SeasonalCapitalCallTemplateStatus.RESOLVED || next == SeasonalCapitalCallTemplateStatus.REOPENED;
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

    public void moveTo(SeasonalCapitalCallTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal capital call template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((minimum - amount) * 100.0) / 100.0;
    }

    public SeasonalCapitalCallTemplate copy() {
        return new SeasonalCapitalCallTemplate(
                code,
                name,
                glAccount,
                minimum,
                tenorDays,
                amount,
                country,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
