package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;

/** One strict attestation draft, with what the planners need to act on it. */
public final class StrictAttestationDraft {
    private final String code;
    private final String name;
    private final String channel;
    private final String label;
    private final String contactEmail;
    private final double exposure;
    private final double ceiling;
    private final int attempts;
    private StrictAttestationDraftStatus status;

    public StrictAttestationDraft(
            String code,
            String name,
            String channel,
            String label,
            String contactEmail,
            double exposure,
            double ceiling,
            int attempts,
            StrictAttestationDraftStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.label = label;
        this.contactEmail = contactEmail;
        this.exposure = exposure;
        this.ceiling = ceiling;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public String getLabel() {
        return label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getAttempts() {
        return attempts;
    }

    public StrictAttestationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAttestationDraftStatus status) {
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

    public boolean canMoveTo(StrictAttestationDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictAttestationDraftStatus.PUBLISHED;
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

    public void moveTo(StrictAttestationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict attestation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict attestation draft", code);
    }

    public double netTotal() {
        return Math.round((ceiling + exposure) * 100.0) / 100.0;
    }

    public StrictAttestationDraft copy() {
        return new StrictAttestationDraft(
                code,
                name,
                channel,
                label,
                contactEmail,
                exposure,
                ceiling,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
