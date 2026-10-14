package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.text.Text;

/** A pending amortization digest as the amortization team keeps it. */
public final class PendingAmortizationDigest {
    private final String code;
    private final String title;
    private final double margin;
    private int expiresAt;
    private final boolean approved;
    private final String name;
    private final String segment;
    private final int endsAt;
    private final String glAccount;
    private PendingAmortizationDigestStatus status;

    public PendingAmortizationDigest(
            String code,
            String title,
            double margin,
            int expiresAt,
            boolean approved,
            String name,
            String segment,
            int endsAt,
            String glAccount,
            PendingAmortizationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.expiresAt = expiresAt;
        this.approved = approved;
        this.name = name;
        this.segment = segment;
        this.endsAt = endsAt;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public PendingAmortizationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAmortizationDigestStatus status) {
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

    public boolean canMoveTo(PendingAmortizationDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PendingAmortizationDigestStatus.IN_PROGRESS || next == PendingAmortizationDigestStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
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

    public void moveTo(PendingAmortizationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending amortization digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) expiresAt + margin) * 100.0) / 100.0;
    }

    public PendingAmortizationDigest copy() {
        return new PendingAmortizationDigest(
                code,
                title,
                margin,
                expiresAt,
                approved,
                name,
                segment,
                endsAt,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
