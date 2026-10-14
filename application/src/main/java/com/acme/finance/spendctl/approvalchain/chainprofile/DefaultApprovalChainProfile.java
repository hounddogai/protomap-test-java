package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;

/** A default approval chain profile. Its code is unique within a tenant. */
public final class DefaultApprovalChainProfile {
    private final String code;
    private String label;
    private String country;
    private final String timezone;
    private final double cost;
    private int graceDays;
    private final String ledgerCode;
    private final String invoiceRef;
    private int expiresAt;
    private final int limit;
    private final int startsAt;
    private DefaultApprovalChainProfileStatus status;

    public DefaultApprovalChainProfile(
            String code,
            String label,
            String country,
            String timezone,
            double cost,
            int graceDays,
            String ledgerCode,
            String invoiceRef,
            int expiresAt,
            int limit,
            int startsAt,
            DefaultApprovalChainProfileStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.timezone = timezone;
        this.cost = cost;
        this.graceDays = graceDays;
        this.ledgerCode = ledgerCode;
        this.invoiceRef = invoiceRef;
        this.expiresAt = expiresAt;
        this.limit = limit;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getCost() {
        return cost;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getLimit() {
        return limit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public DefaultApprovalChainProfileStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultApprovalChainProfileStatus status) {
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

    public boolean canMoveTo(DefaultApprovalChainProfileStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultApprovalChainProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default approval chain profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "default approval chain profile", code);
    }

    public double weightedExposure() {
        return Math.round(((double) expiresAt - (double) limit) * 100.0) / 100.0;
    }

    public DefaultApprovalChainProfile copy() {
        return new DefaultApprovalChainProfile(
                code,
                label,
                country,
                timezone,
                cost,
                graceDays,
                ledgerCode,
                invoiceRef,
                expiresAt,
                limit,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
