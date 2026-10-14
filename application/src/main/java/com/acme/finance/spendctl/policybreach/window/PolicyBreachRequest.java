package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.text.Text;

/** A policy breach request. Its code is unique within a tenant. */
public final class PolicyBreachRequest {
    private final String code;
    private final String title;
    private final String glAccount;
    private final String ownerId;
    private final String invoiceRef;
    private final String region;
    private final double cost;
    private final double amount;
    private final double rate;
    private final String ledgerCode;
    private PolicyBreachRequestStatus status;

    public PolicyBreachRequest(
            String code,
            String title,
            String glAccount,
            String ownerId,
            String invoiceRef,
            String region,
            double cost,
            double amount,
            double rate,
            String ledgerCode,
            PolicyBreachRequestStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.ownerId = ownerId;
        this.invoiceRef = invoiceRef;
        this.region = region;
        this.cost = cost;
        this.amount = amount;
        this.rate = rate;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getRegion() {
        return region;
    }

    public double getCost() {
        return cost;
    }

    public double getAmount() {
        return amount;
    }

    public double getRate() {
        return rate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public PolicyBreachRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachRequestStatus status) {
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

    public boolean canMoveTo(PolicyBreachRequestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PolicyBreachRequestStatus.REOPENED || next == PolicyBreachRequestStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PolicyBreachRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round((rate - amount) * 100.0) / 100.0;
    }

    public PolicyBreachRequest copy() {
        return new PolicyBreachRequest(
                code,
                title,
                glAccount,
                ownerId,
                invoiceRef,
                region,
                cost,
                amount,
                rate,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
