package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.text.Text;

/** A limit breach agreement. Its code is unique within a tenant. */
public final class LimitBreachAgreement {
    private final String code;
    private String name;
    private double exposure;
    private final double interestRate;
    private String glAccount;
    private final int durationMinutes;
    private final int windowDays;
    private final int attempts;
    private String country;
    private final String externalRef;
    private LimitBreachAgreementStatus status;

    public LimitBreachAgreement(
            String code,
            String name,
            double exposure,
            double interestRate,
            String glAccount,
            int durationMinutes,
            int windowDays,
            int attempts,
            String country,
            String externalRef,
            LimitBreachAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.interestRate = interestRate;
        this.glAccount = glAccount;
        this.durationMinutes = durationMinutes;
        this.windowDays = windowDays;
        this.attempts = attempts;
        this.country = country;
        this.externalRef = externalRef;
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

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public LimitBreachAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachAgreementStatus status) {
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

    public boolean canMoveTo(LimitBreachAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == LimitBreachAgreementStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LimitBreachAgreementStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == LimitBreachAgreementStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "limit breach agreement", code);
    }

    public double projectedVolume() {
        return Math.round(((double) durationMinutes - interestRate) * 100.0) / 100.0;
    }

    public LimitBreachAgreement copy() {
        return new LimitBreachAgreement(
                code,
                name,
                exposure,
                interestRate,
                glAccount,
                durationMinutes,
                windowDays,
                attempts,
                country,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
