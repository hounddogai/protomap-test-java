package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.text.Text;

/** A manual remeasurement policy as the remeasurement team keeps it. */
public final class ManualRemeasurementPolicy {
    private String code;
    private String label;
    private int sequence;
    private final String locale;
    private String ledgerCode;
    private final String description;
    private final boolean pinned;
    private final String timezone;
    private final String checksum;
    private final double cost;
    private ManualRemeasurementPolicyStatus status;

    public ManualRemeasurementPolicy(
            String code,
            String label,
            int sequence,
            String locale,
            String ledgerCode,
            String description,
            boolean pinned,
            String timezone,
            String checksum,
            double cost,
            ManualRemeasurementPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.locale = locale;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.pinned = pinned;
        this.timezone = timezone;
        this.checksum = checksum;
        this.cost = cost;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getLocale() {
        return locale;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCost() {
        return cost;
    }

    public ManualRemeasurementPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRemeasurementPolicyStatus status) {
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

    public boolean canMoveTo(ManualRemeasurementPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ManualRemeasurementPolicyStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == ManualRemeasurementPolicyStatus.REOPENED || next == ManualRemeasurementPolicyStatus.ARCHIVED;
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

    public void moveTo(ManualRemeasurementPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual remeasurement policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual remeasurement policy", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) sequence + cost) * 100.0) / 100.0;
    }

    public ManualRemeasurementPolicy copy() {
        return new ManualRemeasurementPolicy(
                code,
                label,
                sequence,
                locale,
                ledgerCode,
                description,
                pinned,
                timezone,
                checksum,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
