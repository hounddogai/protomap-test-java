package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a filing notice and its current status. */
public final class FilingNotice {
    private final String code;
    private String label;
    private int startsAt;
    private String channel;
    private String category;
    private int bookingDate;
    private final String source;
    private final String phone;
    private FilingNoticeStatus status;

    public FilingNotice(
            String code,
            String label,
            int startsAt,
            String channel,
            String category,
            int bookingDate,
            String source,
            String phone,
            FilingNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.channel = channel;
        this.category = category;
        this.bookingDate = bookingDate;
        this.source = source;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getSource() {
        return source;
    }

    public String getPhone() {
        return phone;
    }

    public FilingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(FilingNoticeStatus status) {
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

    public boolean canMoveTo(FilingNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FilingNoticeStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FilingNoticeStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FilingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "filing notice", code);
    }

    public double netExposure() {
        return Math.round((double) bookingDate * (double) startsAt * 100.0) / 100.0;
    }

    public FilingNotice copy() {
        return new FilingNotice(code, label, startsAt, channel, category, bookingDate, source, phone, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
