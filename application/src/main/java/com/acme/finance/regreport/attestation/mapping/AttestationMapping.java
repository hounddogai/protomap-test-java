package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;

/** A attestation mapping as the attestation team keeps it. */
public final class AttestationMapping {
    private final String code;
    private final String label;
    private final double budget;
    private final String costCenter;
    private final String source;
    private AttestationMappingStatus status;

    public AttestationMapping(
            String code,
            String label,
            double budget,
            String costCenter,
            String source,
            AttestationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.costCenter = costCenter;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSource() {
        return source;
    }

    public AttestationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AttestationMappingStatus.REVOKED;
            }
            case GRANTED -> {
                return next == AttestationMappingStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation mapping", code);
    }

    public double measuredValue() {
        return budget;
    }

    public AttestationMapping copy() {
        return new AttestationMapping(code, label, budget, costCenter, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
