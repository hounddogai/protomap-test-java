package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;

/** The record of a primary vendor spend budget and its current status. */
public final class PrimaryVendorSpendBudget {
    private final String code;
    private String name;
    private final double principal;
    private double interestRate;
    private final int batchSize;
    private final double fxRate;
    private final int windowDays;
    private final int valueDate;
    private String contactEmail;
    private PrimaryVendorSpendBudgetStatus status;

    public PrimaryVendorSpendBudget(
            String code,
            String name,
            double principal,
            double interestRate,
            int batchSize,
            double fxRate,
            int windowDays,
            int valueDate,
            String contactEmail,
            PrimaryVendorSpendBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.interestRate = interestRate;
        this.batchSize = batchSize;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.valueDate = valueDate;
        this.contactEmail = contactEmail;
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

    public double getPrincipal() {
        return principal;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public PrimaryVendorSpendBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVendorSpendBudgetStatus status) {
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

    public boolean canMoveTo(PrimaryVendorSpendBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PrimaryVendorSpendBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimaryVendorSpendBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary vendor spend budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round((interestRate + (double) windowDays) * 100.0) / 100.0;
    }

    public PrimaryVendorSpendBudget copy() {
        return new PrimaryVendorSpendBudget(
                code,
                name,
                principal,
                interestRate,
                batchSize,
                fxRate,
                windowDays,
                valueDate,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
