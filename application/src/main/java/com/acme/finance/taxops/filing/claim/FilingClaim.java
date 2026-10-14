package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.text.Text;

/** A filing claim. Its code is unique within a tenant. */
public final class FilingClaim {
    private final String code;
    private final String title;
    private final String channel;
    private final double score;
    private final String externalRef;
    private final int windowDays;
    private final double margin;
    private final double ratio;
    private FilingClaimStatus status;

    public FilingClaim(
            String code,
            String title,
            String channel,
            double score,
            String externalRef,
            int windowDays,
            double margin,
            double ratio,
            FilingClaimStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.score = score;
        this.externalRef = externalRef;
        this.windowDays = windowDays;
        this.margin = margin;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public double getScore() {
        return score;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMargin() {
        return margin;
    }

    public double getRatio() {
        return ratio;
    }

    public FilingClaimStatus getStatus() {
        return status;
    }

    public void setStatus(FilingClaimStatus status) {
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

    public boolean canMoveTo(FilingClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FilingClaimStatus.FAILED;
            }
            case DONE -> {
                return next == FilingClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((ratio - margin) * 100.0) / 100.0;
    }

    public FilingClaim copy() {
        return new FilingClaim(code, title, channel, score, externalRef, windowDays, margin, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
