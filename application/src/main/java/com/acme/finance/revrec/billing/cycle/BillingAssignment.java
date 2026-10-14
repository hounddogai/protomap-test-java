package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** The record of a billing assignment and its current status. */
public final class BillingAssignment {
    private String code;
    private String title;
    private final String name;
    private String phone;
    private final List<String> tags;
    private final int capacity;
    private final String ownerId;
    private final Map<String, String> attributes;
    private BillingAssignmentStatus status;

    public BillingAssignment(
            String code,
            String title,
            String name,
            String phone,
            List<String> tags,
            int capacity,
            String ownerId,
            Map<String, String> attributes,
            BillingAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.phone = phone;
        this.tags = tags;
        this.capacity = capacity;
        this.ownerId = ownerId;
        this.attributes = attributes;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public BillingAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(BillingAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BillingAssignmentStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == BillingAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BillingAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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

    public double measuredValue() {
        return (double) capacity;
    }

    public BillingAssignment copy() {
        return new BillingAssignment(code, title, name, phone, tags, capacity, ownerId, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
