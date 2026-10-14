package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.text.Text;

/** A credit line agreement. Its code is unique within a tenant. */
public final class CreditLineAgreement {
    private final String code;
    private final String title;
    private final int valueDate;
    private final double minimum;
    private final String currency;
    private final double taxRate;
    private final double interestRate;
    private final double budget;
    private final String category;
    private final double cost;
    private CreditLineAgreementStatus status;

    public CreditLineAgreement(
            String code,
            String title,
            int valueDate,
            double minimum,
            String currency,
            double taxRate,
            double interestRate,
            double budget,
            String category,
            double cost,
            CreditLineAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.minimum = minimum;
        this.currency = currency;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.budget = budget;
        this.category = category;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCurrency() {
        return currency;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getBudget() {
        return budget;
    }

    public String getCategory() {
        return category;
    }

    public double getCost() {
        return cost;
    }

    public CreditLineAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineAgreementStatus status) {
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

    public boolean canMoveTo(CreditLineAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CreditLineAgreementStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == CreditLineAgreementStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CreditLineAgreementStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round(cost * budget * 100.0) / 100.0;
    }

    public CreditLineAgreement copy() {
        return new CreditLineAgreement(
                code,
                title,
                valueDate,
                minimum,
                currency,
                taxRate,
                interestRate,
                budget,
                category,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
