package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.text.Text;

/** A fund plan as the fund team keeps it. */
public final class FundPlan {
    private String code;
    private String label;
    private final String fiscalPeriod;
    private String locale;
    private final String notes;
    private int quantity;
    private FundPlanStatus status;

    public FundPlan(
            String code,
            String label,
            String fiscalPeriod,
            String locale,
            String notes,
            int quantity,
            FundPlanStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.notes = notes;
        this.quantity = quantity;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getNotes() {
        return notes;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public FundPlanStatus getStatus() {
        return status;
    }

    public void setStatus(FundPlanStatus status) {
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

    public boolean canMoveTo(FundPlanStatus next) {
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
                return next == FundPlanStatus.REJECTED || next == FundPlanStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public FundPlan copy() {
        return new FundPlan(code, label, fiscalPeriod, locale, notes, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
