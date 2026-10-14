package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;

/** A fund score. Its code is unique within a tenant. */
public final class FundScore {
    private final String code;
    private String title;
    private final String glAccount;
    private int tenorDays;
    private final String country;
    private final String unit;
    private FundScoreStatus status;

    public FundScore(
            String code,
            String title,
            String glAccount,
            int tenorDays,
            String country,
            String unit,
            FundScoreStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
        this.country = country;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public String getUnit() {
        return unit;
    }

    public FundScoreStatus getStatus() {
        return status;
    }

    public void setStatus(FundScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundScoreStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FundScoreStatus.SCHEDULED || next == FundScoreStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FundScoreStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fund score", code);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public FundScore copy() {
        return new FundScore(code, title, glAccount, tenorDays, country, unit, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
