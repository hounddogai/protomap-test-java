package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;

/** A fallback deferral bundle. Its code is unique within a tenant. */
public final class FallbackDeferralBundle {
    private final String code;
    private final String title;
    private int durationMinutes;
    private final double taxRate;
    private String channel;
    private int endsAt;
    private final double weight;
    private final boolean pinned;
    private FallbackDeferralBundleStatus status;

    public FallbackDeferralBundle(
            String code,
            String title,
            int durationMinutes,
            double taxRate,
            String channel,
            int endsAt,
            double weight,
            boolean pinned,
            FallbackDeferralBundleStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
        this.channel = channel;
        this.endsAt = endsAt;
        this.weight = weight;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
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

    public boolean isPinned() {
        return pinned;
    }

    public FallbackDeferralBundleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDeferralBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackDeferralBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FallbackDeferralBundleStatus.DONE || next == FallbackDeferralBundleStatus.FAILED;
            }
            case DONE -> {
                return next == FallbackDeferralBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDeferralBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback deferral bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round((taxRate - (double) endsAt) * 100.0) / 100.0;
    }

    public FallbackDeferralBundle copy() {
        return new FallbackDeferralBundle(
                code,
                title,
                durationMinutes,
                taxRate,
                channel,
                endsAt,
                weight,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
