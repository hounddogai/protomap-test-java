package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.text.Text;

/** One journal mapping, with what the planners need to act on it. */
public final class JournalMapping {
    private final String code;
    private final String title;
    private final String category;
    private final int limit;
    private final double interestRate;
    private final String phone;
    private final String channel;
    private final int graceDays;
    private final String ownerId;
    private final String name;
    private JournalMappingStatus status;

    public JournalMapping(
            String code,
            String title,
            String category,
            int limit,
            double interestRate,
            String phone,
            String channel,
            int graceDays,
            String ownerId,
            String name,
            JournalMappingStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.limit = limit;
        this.interestRate = interestRate;
        this.phone = phone;
        this.channel = channel;
        this.graceDays = graceDays;
        this.ownerId = ownerId;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public int getLimit() {
        return limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getPhone() {
        return phone;
    }

    public String getChannel() {
        return channel;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public JournalMappingStatus getStatus() {
        return status;
    }

    public void setStatus(JournalMappingStatus status) {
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

    public boolean canMoveTo(JournalMappingStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == JournalMappingStatus.STOPPED;
            }
            case DRAINING -> {
                return next == JournalMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(JournalMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveTotal() {
        return Math.round(((double) graceDays - interestRate) * 100.0) / 100.0;
    }

    public JournalMapping copy() {
        return new JournalMapping(
                code,
                title,
                category,
                limit,
                interestRate,
                phone,
                channel,
                graceDays,
                ownerId,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
