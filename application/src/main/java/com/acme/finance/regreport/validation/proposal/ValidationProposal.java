package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.text.Text;

/** A validation proposal. Its code is unique within a tenant. */
public final class ValidationProposal {
    private String code;
    private String label;
    private String region;
    private String contactEmail;
    private final double maximum;
    private ValidationProposalStatus status;

    public ValidationProposal(
            String code,
            String label,
            String region,
            String contactEmail,
            double maximum,
            ValidationProposalStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.contactEmail = contactEmail;
        this.maximum = maximum;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getMaximum() {
        return maximum;
    }

    public ValidationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationProposalStatus status) {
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

    public boolean canMoveTo(ValidationProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ValidationProposalStatus.GRANTED || next == ValidationProposalStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ValidationProposalStatus.REVOKED;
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

    public void moveTo(ValidationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return maximum;
    }

    public ValidationProposal copy() {
        return new ValidationProposal(code, label, region, contactEmail, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
