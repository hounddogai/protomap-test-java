package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A manual right of use request as the right of use team keeps it. */
public final class ManualRightOfUseRequest {
    private final String code;
    private final String name;
    private int createdAt;
    private final double discount;
    private final int quantity;
    private int version;
    private final String description;
    private final String counterparty;
    private final int windowDays;
    private final Map<String, String> attributes;
    private ManualRightOfUseRequestStatus status;

    public ManualRightOfUseRequest(
            String code,
            String name,
            int createdAt,
            double discount,
            int quantity,
            int version,
            String description,
            String counterparty,
            int windowDays,
            Map<String, String> attributes,
            ManualRightOfUseRequestStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.discount = discount;
        this.quantity = quantity;
        this.version = version;
        this.description = description;
        this.counterparty = counterparty;
        this.windowDays = windowDays;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ManualRightOfUseRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRightOfUseRequestStatus status) {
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

    public boolean canMoveTo(ManualRightOfUseRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ManualRightOfUseRequestStatus.IN_PROGRESS || next == ManualRightOfUseRequestStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ManualRightOfUseRequestStatus.COMPLETED || next == ManualRightOfUseRequestStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ManualRightOfUseRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualRightOfUseRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual right of use request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double weightedValue() {
        return Math.round(((double) createdAt - (double) version) * 100.0) / 100.0;
    }

    public ManualRightOfUseRequest copy() {
        return new ManualRightOfUseRequest(
                code,
                name,
                createdAt,
                discount,
                quantity,
                version,
                description,
                counterparty,
                windowDays,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
