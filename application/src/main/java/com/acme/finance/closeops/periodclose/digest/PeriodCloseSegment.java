package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.text.Text;

/** One period close segment, with what the planners need to act on it. */
public final class PeriodCloseSegment {
    private String code;
    private final String title;
    private String channel;
    private String currency;
    private final String summary;
    private final String contactEmail;
    private int quantity;
    private PeriodCloseSegmentStatus status;

    public PeriodCloseSegment(
            String code,
            String title,
            String channel,
            String currency,
            String summary,
            String contactEmail,
            int quantity,
            PeriodCloseSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.currency = currency;
        this.summary = summary;
        this.contactEmail = contactEmail;
        this.quantity = quantity;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getSummary() {
        return summary;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public PeriodCloseSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseSegmentStatus status) {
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

    public boolean canMoveTo(PeriodCloseSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PeriodCloseSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PeriodCloseSegment copy() {
        return new PeriodCloseSegment(code, title, channel, currency, summary, contactEmail, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
