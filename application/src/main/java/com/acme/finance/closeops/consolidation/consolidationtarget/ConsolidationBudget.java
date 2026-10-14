package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A consolidation budget. Its code is unique within a tenant. */
public final class ConsolidationBudget {
    private final String code;
    private String name;
    private int revision;
    private String costCenter;
    private String contactEmail;
    private final Map<String, String> attributes;
    private final int limit;
    private ConsolidationBudgetStatus status;

    public ConsolidationBudget(
            String code,
            String name,
            int revision,
            String costCenter,
            String contactEmail,
            Map<String, String> attributes,
            int limit,
            ConsolidationBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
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

    public int getLimit() {
        return limit;
    }

    public ConsolidationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationBudgetStatus status) {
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

    public boolean canMoveTo(ConsolidationBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ConsolidationBudgetStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ConsolidationBudgetStatus.REJECTED || next == ConsolidationBudgetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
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

    public double adjustedVolume() {
        return Math.round(((double) limit + (double) revision) * 100.0) / 100.0;
    }

    public ConsolidationBudget copy() {
        return new ConsolidationBudget(code, name, revision, costCenter, contactEmail, attributes, limit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
