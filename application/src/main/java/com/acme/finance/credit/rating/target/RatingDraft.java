package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rating draft as the rating team keeps it. */
public final class RatingDraft {
    private String code;
    private String label;
    private final int limit;
    private final Map<String, String> attributes;
    private final String channel;
    private int bookingDate;
    private RatingDraftStatus status;

    public RatingDraft(
            String code,
            String label,
            int limit,
            Map<String, String> attributes,
            String channel,
            int bookingDate,
            RatingDraftStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.attributes = attributes;
        this.channel = channel;
        this.bookingDate = bookingDate;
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

    public int getLimit() {
        return limit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChannel() {
        return channel;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public RatingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RatingDraftStatus status) {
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

    public boolean canMoveTo(RatingDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RatingDraftStatus.IN_PROGRESS || next == RatingDraftStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == RatingDraftStatus.COMPLETED;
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

    public void moveTo(RatingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "rating draft", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedValue() {
        return Math.round(((double) bookingDate - (double) limit) * 100.0) / 100.0;
    }

    public RatingDraft copy() {
        return new RatingDraft(code, label, limit, attributes, channel, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
