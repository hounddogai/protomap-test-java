package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;

/** The record of a tax lot rule and its current status. */
public final class TaxLotRule {
    private final String code;
    private final String name;
    private final double budget;
    private final String contactEmail;
    private final double rate;
    private TaxLotRuleStatus status;

    public TaxLotRule(
            String code,
            String name,
            double budget,
            String contactEmail,
            double rate,
            TaxLotRuleStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.contactEmail = contactEmail;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRate() {
        return rate;
    }

    public TaxLotRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotRuleStatus status) {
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

    public boolean canMoveTo(TaxLotRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == TaxLotRuleStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TaxLotRuleStatus.DONE;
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

    public void moveTo(TaxLotRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round(budget * rate * 100.0) / 100.0;
    }

    public TaxLotRule copy() {
        return new TaxLotRule(code, name, budget, contactEmail, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
