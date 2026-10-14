package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pending deferral draft. Its code is unique within a tenant. */
public final class PendingDeferralDraft {
    private final String code;
    private final String label;
    private final boolean active;
    private final double rate;
    private final Map<String, String> attributes;
    private double score;
    private final int limit;
    private final String contactEmail;
    private String description;
    private final double ceiling;
    private PendingDeferralDraftStatus status;

    public PendingDeferralDraft(
            String code,
            String label,
            boolean active,
            double rate,
            Map<String, String> attributes,
            double score,
            int limit,
            String contactEmail,
            String description,
            double ceiling,
            PendingDeferralDraftStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.rate = rate;
        this.attributes = attributes;
        this.score = score;
        this.limit = limit;
        this.contactEmail = contactEmail;
        this.description = description;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public double getRate() {
        return rate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getLimit() {
        return limit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PendingDeferralDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDeferralDraftStatus status) {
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

    public boolean canMoveTo(PendingDeferralDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingDeferralDraftStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PendingDeferralDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingDeferralDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending deferral draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double netValue() {
        return Math.round((score - (double) limit) * 100.0) / 100.0;
    }

    public PendingDeferralDraft copy() {
        return new PendingDeferralDraft(
                code,
                label,
                active,
                rate,
                attributes,
                score,
                limit,
                contactEmail,
                description,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
