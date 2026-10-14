package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;

/** One adaptive nav review, with what the planners need to act on it. */
public final class AdaptiveNavReview {
    private String code;
    private String label;
    private String contactEmail;
    private final int sequence;
    private final int windowDays;
    private AdaptiveNavReviewStatus status;

    public AdaptiveNavReview(
            String code,
            String label,
            String contactEmail,
            int sequence,
            int windowDays,
            AdaptiveNavReviewStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.sequence = sequence;
        this.windowDays = windowDays;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getSequence() {
        return sequence;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public AdaptiveNavReviewStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveNavReviewStatus status) {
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

    public boolean canMoveTo(AdaptiveNavReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AdaptiveNavReviewStatus.PUBLISHED || next == AdaptiveNavReviewStatus.RETIRED;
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

    public void moveTo(AdaptiveNavReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive nav review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(((double) sequence - (double) windowDays) * 100.0) / 100.0;
    }

    public AdaptiveNavReview copy() {
        return new AdaptiveNavReview(code, label, contactEmail, sequence, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
