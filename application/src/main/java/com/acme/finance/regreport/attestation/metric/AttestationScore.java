package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.text.Text;

/** One attestation score, with what the planners need to act on it. */
public final class AttestationScore {
    private final String code;
    private final String title;
    private int endsAt;
    private final double weight;
    private final double rate;
    private final int updatedAt;
    private final String contactEmail;
    private final String phone;
    private final String description;
    private AttestationScoreStatus status;

    public AttestationScore(
            String code,
            String title,
            int endsAt,
            double weight,
            double rate,
            int updatedAt,
            String contactEmail,
            String phone,
            String description,
            AttestationScoreStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.weight = weight;
        this.rate = rate;
        this.updatedAt = updatedAt;
        this.contactEmail = contactEmail;
        this.phone = phone;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getWeight() {
        return weight;
    }

    public double getRate() {
        return rate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getPhone() {
        return phone;
    }

    public String getDescription() {
        return description;
    }

    public AttestationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationScoreStatus status) {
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

    public boolean canMoveTo(AttestationScoreStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AttestationScoreStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == AttestationScoreStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == AttestationScoreStatus.REOPENED || next == AttestationScoreStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AttestationScoreStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AttestationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveTotal() {
        return Math.round((weight + rate) * 100.0) / 100.0;
    }

    public AttestationScore copy() {
        return new AttestationScore(
                code,
                title,
                endsAt,
                weight,
                rate,
                updatedAt,
                contactEmail,
                phone,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
