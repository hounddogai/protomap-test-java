package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;

/** One adaptive credit line manifest, with what the planners need to act on it. */
public final class AdaptiveCreditLineManifest {
    private String code;
    private String label;
    private final boolean archived;
    private int expiresAt;
    private final double exposure;
    private String segment;
    private final boolean approved;
    private final String currency;
    private double score;
    private AdaptiveCreditLineManifestStatus status;

    public AdaptiveCreditLineManifest(
            String code,
            String label,
            boolean archived,
            int expiresAt,
            double exposure,
            String segment,
            boolean approved,
            String currency,
            double score,
            AdaptiveCreditLineManifestStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.expiresAt = expiresAt;
        this.exposure = exposure;
        this.segment = segment;
        this.approved = approved;
        this.currency = currency;
        this.score = score;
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

    public boolean isArchived() {
        return archived;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getExposure() {
        return exposure;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public AdaptiveCreditLineManifestStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCreditLineManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveCreditLineManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveCreditLineManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive credit line manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round((exposure - score) * 100.0) / 100.0;
    }

    public AdaptiveCreditLineManifest copy() {
        return new AdaptiveCreditLineManifest(
                code,
                label,
                archived,
                expiresAt,
                exposure,
                segment,
                approved,
                currency,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
