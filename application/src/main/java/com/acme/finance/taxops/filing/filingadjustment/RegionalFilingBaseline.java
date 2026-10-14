package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.text.Text;

/** A regional filing baseline as the filing team keeps it. */
public final class RegionalFilingBaseline {
    private String code;
    private String name;
    private int retries;
    private final double principal;
    private final double exposure;
    private final double rate;
    private final int windowDays;
    private final String category;
    private int endsAt;
    private final int attempts;
    private final double interestRate;
    private RegionalFilingBaselineStatus status;

    public RegionalFilingBaseline(
            String code,
            String name,
            int retries,
            double principal,
            double exposure,
            double rate,
            int windowDays,
            String category,
            int endsAt,
            int attempts,
            double interestRate,
            RegionalFilingBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.principal = principal;
        this.exposure = exposure;
        this.rate = rate;
        this.windowDays = windowDays;
        this.category = category;
        this.endsAt = endsAt;
        this.attempts = attempts;
        this.interestRate = interestRate;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRate() {
        return rate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCategory() {
        return category;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public RegionalFilingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalFilingBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalFilingBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RegionalFilingBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalFilingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional filing baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) retries - interestRate) * 100.0) / 100.0;
    }

    public RegionalFilingBaseline copy() {
        return new RegionalFilingBaseline(
                code,
                name,
                retries,
                principal,
                exposure,
                rate,
                windowDays,
                category,
                endsAt,
                attempts,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
