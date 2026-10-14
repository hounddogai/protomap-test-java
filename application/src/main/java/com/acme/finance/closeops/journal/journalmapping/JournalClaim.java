package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A journal claim. Its code is unique within a tenant. */
public final class JournalClaim {
    private final String code;
    private final String label;
    private final int quantity;
    private String contactEmail;
    private final Map<String, String> attributes;
    private String reviewer;
    private JournalClaimStatus status;

    public JournalClaim(
            String code,
            String label,
            int quantity,
            String contactEmail,
            Map<String, String> attributes,
            String reviewer,
            JournalClaimStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public JournalClaimStatus getStatus() {
        return status;
    }

    public void setStatus(JournalClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == JournalClaimStatus.RUNNING || next == JournalClaimStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == JournalClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(JournalClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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
        return (double) quantity;
    }

    public JournalClaim copy() {
        return new JournalClaim(code, label, quantity, contactEmail, attributes, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
