package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.text.Text;

/** A purchase card request as the purchase card team keeps it. */
public final class PurchaseCardRequest {
    private final String code;
    private final String title;
    private final int attempts;
    private final String channel;
    private final String summary;
    private final String locale;
    private PurchaseCardRequestStatus status;

    public PurchaseCardRequest(
            String code,
            String title,
            int attempts,
            String channel,
            String summary,
            String locale,
            PurchaseCardRequestStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.channel = channel;
        this.summary = summary;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getChannel() {
        return channel;
    }

    public String getSummary() {
        return summary;
    }

    public String getLocale() {
        return locale;
    }

    public PurchaseCardRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardRequestStatus status) {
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

    public boolean canMoveTo(PurchaseCardRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PurchaseCardRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public PurchaseCardRequest copy() {
        return new PurchaseCardRequest(code, title, attempts, channel, summary, locale, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
