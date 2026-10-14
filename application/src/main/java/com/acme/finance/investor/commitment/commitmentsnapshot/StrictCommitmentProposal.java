package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a strict commitment proposal and its current status. */
public final class StrictCommitmentProposal {
    private String code;
    private final String label;
    private final String locale;
    private final Map<String, String> attributes;
    private final String ownerId;
    private double maximum;
    private StrictCommitmentProposalStatus status;

    public StrictCommitmentProposal(
            String code,
            String label,
            String locale,
            Map<String, String> attributes,
            String ownerId,
            double maximum,
            StrictCommitmentProposalStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.attributes = attributes;
        this.ownerId = ownerId;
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

    public String getLocale() {
        return locale;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public StrictCommitmentProposalStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCommitmentProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictCommitmentProposalStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == StrictCommitmentProposalStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == StrictCommitmentProposalStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictCommitmentProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict commitment proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict commitment proposal", code);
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

    public double measuredValue() {
        return maximum;
    }

    public StrictCommitmentProposal copy() {
        return new StrictCommitmentProposal(code, label, locale, attributes, ownerId, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
