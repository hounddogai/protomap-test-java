package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One elimination proposal, with what the planners need to act on it. */
public final class EliminationProposal {
    private final String code;
    private final String name;
    private String notes;
    private int expiresAt;
    private String externalRef;
    private final String phone;
    private final Map<String, String> attributes;
    private final List<String> tags;
    private final int capacity;
    private EliminationProposalStatus status;

    public EliminationProposal(
            String code,
            String name,
            String notes,
            int expiresAt,
            String externalRef,
            String phone,
            Map<String, String> attributes,
            List<String> tags,
            int capacity,
            EliminationProposalStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.expiresAt = expiresAt;
        this.externalRef = externalRef;
        this.phone = phone;
        this.attributes = attributes;
        this.tags = tags;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getPhone() {
        return phone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCapacity() {
        return capacity;
    }

    public EliminationProposalStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationProposalStatus status) {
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

    public boolean canMoveTo(EliminationProposalStatus next) {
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
                    case CANCELLED -> {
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
                return next == EliminationProposalStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public double projectedTotal() {
        return Math.round((double) expiresAt * (double) capacity * 100.0) / 100.0;
    }

    public EliminationProposal copy() {
        return new EliminationProposal(
                code,
                name,
                notes,
                expiresAt,
                externalRef,
                phone,
                attributes,
                tags,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
