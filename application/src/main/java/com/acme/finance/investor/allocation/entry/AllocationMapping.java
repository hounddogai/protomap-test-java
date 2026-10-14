package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;

/** A allocation mapping. Its code is unique within a tenant. */
public final class AllocationMapping {
    private final String code;
    private final String label;
    private int createdAt;
    private final String phone;
    private final String channel;
    private final boolean approved;
    private final String counterparty;
    private final String name;
    private AllocationMappingStatus status;

    public AllocationMapping(
            String code,
            String label,
            int createdAt,
            String phone,
            String channel,
            boolean approved,
            String counterparty,
            String name,
            AllocationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.phone = phone;
        this.channel = channel;
        this.approved = approved;
        this.counterparty = counterparty;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getName() {
        return name;
    }

    public AllocationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationMappingStatus status) {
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

    public boolean canMoveTo(AllocationMappingStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AllocationMappingStatus.WARMING || next == AllocationMappingStatus.READY;
            }
            case WARMING -> {
                return next == AllocationMappingStatus.READY;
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
                return next == AllocationMappingStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public AllocationMapping copy() {
        return new AllocationMapping(code, label, createdAt, phone, channel, approved, counterparty, name, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
