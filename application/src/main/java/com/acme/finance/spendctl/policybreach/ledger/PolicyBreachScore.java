package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.text.Text;

/** A policy breach score as the policy breach team keeps it. */
public final class PolicyBreachScore {
    private String code;
    private String name;
    private final int windowDays;
    private final double margin;
    private final int durationMinutes;
    private final String counterparty;
    private double fxRate;
    private String entityCode;
    private final String country;
    private final String invoiceRef;
    private PolicyBreachScoreStatus status;

    public PolicyBreachScore(
            String code,
            String name,
            int windowDays,
            double margin,
            int durationMinutes,
            String counterparty,
            double fxRate,
            String entityCode,
            String country,
            String invoiceRef,
            PolicyBreachScoreStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.margin = margin;
        this.durationMinutes = durationMinutes;
        this.counterparty = counterparty;
        this.fxRate = fxRate;
        this.entityCode = entityCode;
        this.country = country;
        this.invoiceRef = invoiceRef;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getMargin() {
        return margin;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCountry() {
        return country;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PolicyBreachScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachScoreStatus status) {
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

    public boolean canMoveTo(PolicyBreachScoreStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PolicyBreachScoreStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == PolicyBreachScoreStatus.REOPENED || next == PolicyBreachScoreStatus.ARCHIVED;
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

    public void moveTo(PolicyBreachScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveExposure() {
        return Math.round((fxRate - (double) windowDays) * 100.0) / 100.0;
    }

    public PolicyBreachScore copy() {
        return new PolicyBreachScore(
                code,
                name,
                windowDays,
                margin,
                durationMinutes,
                counterparty,
                fxRate,
                entityCode,
                country,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
