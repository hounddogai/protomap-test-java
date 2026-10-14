package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.text.Text;

/** A provision entry as the provision team keeps it. */
public final class ProvisionEntry {
    private final String code;
    private String title;
    private final boolean pinned;
    private final double discount;
    private final String channel;
    private String category;
    private ProvisionEntryStatus status;

    public ProvisionEntry(
            String code,
            String title,
            boolean pinned,
            double discount,
            String channel,
            String category,
            ProvisionEntryStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.discount = discount;
        this.channel = channel;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChannel() {
        return channel;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public ProvisionEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ProvisionEntryStatus.PENDING || next == ProvisionEntryStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ProvisionEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return discount;
    }

    public ProvisionEntry copy() {
        return new ProvisionEntry(code, title, pinned, discount, channel, category, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
