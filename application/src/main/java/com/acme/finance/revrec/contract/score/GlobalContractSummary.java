package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;

/** The record of a global contract summary and its current status. */
public final class GlobalContractSummary {
    private String code;
    private String label;
    private String currency;
    private int updatedAt;
    private String phone;
    private final int priority;
    private final double budget;
    private final String timezone;
    private final double taxRate;
    private final String category;
    private final double rate;
    private GlobalContractSummaryStatus status;

    public GlobalContractSummary(
            String code,
            String label,
            String currency,
            int updatedAt,
            String phone,
            int priority,
            double budget,
            String timezone,
            double taxRate,
            String category,
            double rate,
            GlobalContractSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.updatedAt = updatedAt;
        this.phone = phone;
        this.priority = priority;
        this.budget = budget;
        this.timezone = timezone;
        this.taxRate = taxRate;
        this.category = category;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getPriority() {
        return priority;
    }

    public double getBudget() {
        return budget;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCategory() {
        return category;
    }

    public double getRate() {
        return rate;
    }

    public GlobalContractSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalContractSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalContractSummaryStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalContractSummaryStatus.DONE || next == GlobalContractSummaryStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalContractSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global contract summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round((taxRate + (double) updatedAt) * 100.0) / 100.0;
    }

    public GlobalContractSummary copy() {
        return new GlobalContractSummary(
                code,
                label,
                currency,
                updatedAt,
                phone,
                priority,
                budget,
                timezone,
                taxRate,
                category,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
