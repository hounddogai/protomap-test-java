package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;

/** The record of a legacy validation digest and its current status. */
public final class LegacyValidationDigest {
    private String code;
    private String title;
    private final boolean approved;
    private final double approvalLimit;
    private final int limit;
    private String ownerId;
    private double margin;
    private final double minimum;
    private int startsAt;
    private final int endsAt;
    private LegacyValidationDigestStatus status;

    public LegacyValidationDigest(
            String code,
            String title,
            boolean approved,
            double approvalLimit,
            int limit,
            String ownerId,
            double margin,
            double minimum,
            int startsAt,
            int endsAt,
            LegacyValidationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.approvalLimit = approvalLimit;
        this.limit = limit;
        this.ownerId = ownerId;
        this.margin = margin;
        this.minimum = minimum;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getLimit() {
        return limit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public LegacyValidationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyValidationDigestStatus status) {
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

    public boolean canMoveTo(LegacyValidationDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LegacyValidationDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LegacyValidationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy validation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy validation digest", code);
    }

    public double adjustedLoad() {
        return Math.round((margin + minimum) * 100.0) / 100.0;
    }

    public LegacyValidationDigest copy() {
        return new LegacyValidationDigest(
                code,
                title,
                approved,
                approvalLimit,
                limit,
                ownerId,
                margin,
                minimum,
                startsAt,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
