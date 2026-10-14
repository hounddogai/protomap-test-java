package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a fallback nexus ledger and its current status. */
public final class FallbackNexusLedger {
    private final String code;
    private final String label;
    private final int graceDays;
    private final double cost;
    private final String fiscalPeriod;
    private final double approvalLimit;
    private final int valueDate;
    private final String contactEmail;
    private final Map<String, String> attributes;
    private FallbackNexusLedgerStatus status;

    public FallbackNexusLedger(
            String code,
            String label,
            int graceDays,
            double cost,
            String fiscalPeriod,
            double approvalLimit,
            int valueDate,
            String contactEmail,
            Map<String, String> attributes,
            FallbackNexusLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.cost = cost;
        this.fiscalPeriod = fiscalPeriod;
        this.approvalLimit = approvalLimit;
        this.valueDate = valueDate;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCost() {
        return cost;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public FallbackNexusLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackNexusLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackNexusLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FallbackNexusLedgerStatus.DRAINING;
            }
            case WARMING -> {
                return next == FallbackNexusLedgerStatus.DRAINING;
            }
            case READY -> {
                return next == FallbackNexusLedgerStatus.STOPPED;
            }
            case DRAINING -> {
                return next == FallbackNexusLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackNexusLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback nexus ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netLoad() {
        return Math.round((cost - (double) graceDays) * 100.0) / 100.0;
    }

    public FallbackNexusLedger copy() {
        return new FallbackNexusLedger(
                code,
                label,
                graceDays,
                cost,
                fiscalPeriod,
                approvalLimit,
                valueDate,
                contactEmail,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
