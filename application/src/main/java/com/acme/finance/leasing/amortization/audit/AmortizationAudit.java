package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.kit.text.Text;

/** One amortization audit, with what the planners need to act on it. */
public final class AmortizationAudit {
    private final String code;
    private final String title;
    private final String country;
    private final boolean archived;
    private final double amount;
    private String costCenter;
    private AmortizationAuditStatus status;

    public AmortizationAudit(
            String code,
            String title,
            String country,
            boolean archived,
            double amount,
            String costCenter,
            AmortizationAuditStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.archived = archived;
        this.amount = amount;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getAmount() {
        return amount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public AmortizationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationAuditStatus status) {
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

    public boolean canMoveTo(AmortizationAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == AmortizationAuditStatus.QUEUED || next == AmortizationAuditStatus.RUNNING;
            }
            case QUEUED -> {
                return next == AmortizationAuditStatus.RUNNING;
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

    public void moveTo(AmortizationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "amortization audit", code);
    }

    public double measuredValue() {
        return amount;
    }

    public AmortizationAudit copy() {
        return new AmortizationAudit(code, title, country, archived, amount, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
