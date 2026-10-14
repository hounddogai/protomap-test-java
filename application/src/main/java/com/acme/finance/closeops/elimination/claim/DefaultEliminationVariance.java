package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;

/** A default elimination variance as the elimination team keeps it. */
public final class DefaultEliminationVariance {
    private String code;
    private String title;
    private final boolean approved;
    private int updatedAt;
    private final String segment;
    private final double ceiling;
    private final String source;
    private int graceDays;
    private DefaultEliminationVarianceStatus status;

    public DefaultEliminationVariance(
            String code,
            String title,
            boolean approved,
            int updatedAt,
            String segment,
            double ceiling,
            String source,
            int graceDays,
            DefaultEliminationVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.updatedAt = updatedAt;
        this.segment = segment;
        this.ceiling = ceiling;
        this.source = source;
        this.graceDays = graceDays;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSegment() {
        return segment;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSource() {
        return source;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public DefaultEliminationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultEliminationVarianceStatus status) {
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

    public boolean canMoveTo(DefaultEliminationVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == DefaultEliminationVarianceStatus.COMPLETED || next == DefaultEliminationVarianceStatus.CANCELLED;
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

    public void moveTo(DefaultEliminationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default elimination variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netExposure() {
        return Math.round(((double) updatedAt - (double) graceDays) * 100.0) / 100.0;
    }

    public DefaultEliminationVariance copy() {
        return new DefaultEliminationVariance(
                code,
                title,
                approved,
                updatedAt,
                segment,
                ceiling,
                source,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
