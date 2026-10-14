package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A primary commitment schedule as the commitment team keeps it. */
public final class PrimaryCommitmentSchedule {
    private String code;
    private String label;
    private final Map<String, String> attributes;
    private String externalRef;
    private String phone;
    private double floorValue;
    private final String ledgerCode;
    private final int retries;
    private PrimaryCommitmentScheduleStatus status;

    public PrimaryCommitmentSchedule(
            String code,
            String label,
            Map<String, String> attributes,
            String externalRef,
            String phone,
            double floorValue,
            String ledgerCode,
            int retries,
            PrimaryCommitmentScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.externalRef = externalRef;
        this.phone = phone;
        this.floorValue = floorValue;
        this.ledgerCode = ledgerCode;
        this.retries = retries;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getRetries() {
        return retries;
    }

    public PrimaryCommitmentScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCommitmentScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryCommitmentScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PrimaryCommitmentScheduleStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == PrimaryCommitmentScheduleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCommitmentScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary commitment schedule %s cannot move from %s to %s", code, status, next));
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

    public double projectedLoad() {
        return Math.round(((double) retries - floorValue) * 100.0) / 100.0;
    }

    public PrimaryCommitmentSchedule copy() {
        return new PrimaryCommitmentSchedule(
                code,
                label,
                attributes,
                externalRef,
                phone,
                floorValue,
                ledgerCode,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
