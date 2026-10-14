package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A reconciliation digest. Its code is unique within a tenant. */
public final class ReconciliationDigest {
    private final String code;
    private String label;
    private final String contactEmail;
    private double budget;
    private final List<String> tags;
    private final int limit;
    private final int quantity;
    private int endsAt;
    private String externalRef;
    private ReconciliationDigestStatus status;

    public ReconciliationDigest(
            String code,
            String label,
            String contactEmail,
            double budget,
            List<String> tags,
            int limit,
            int quantity,
            int endsAt,
            String externalRef,
            ReconciliationDigestStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.tags = tags;
        this.limit = limit;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.externalRef = externalRef;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getLimit() {
        return limit;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public ReconciliationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationDigestStatus status) {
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

    public boolean canMoveTo(ReconciliationDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ReconciliationDigestStatus.ACTIVE || next == ReconciliationDigestStatus.CLOSED;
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
                return next == ReconciliationDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "reconciliation digest", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) quantity + (double) limit) * 100.0) / 100.0;
    }

    public ReconciliationDigest copy() {
        return new ReconciliationDigest(
                code,
                label,
                contactEmail,
                budget,
                tags,
                limit,
                quantity,
                endsAt,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
