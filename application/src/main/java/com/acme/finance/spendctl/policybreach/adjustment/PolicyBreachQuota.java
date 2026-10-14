package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A policy breach quota as the policy breach team keeps it. */
public final class PolicyBreachQuota {
    private final String code;
    private final String title;
    private final double principal;
    private final String name;
    private final String costCenter;
    private final int limit;
    private final double margin;
    private final Map<String, String> attributes;
    private int revision;
    private final String ledgerCode;
    private PolicyBreachQuotaStatus status;

    public PolicyBreachQuota(
            String code,
            String title,
            double principal,
            String name,
            String costCenter,
            int limit,
            double margin,
            Map<String, String> attributes,
            int revision,
            String ledgerCode,
            PolicyBreachQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.name = name;
        this.costCenter = costCenter;
        this.limit = limit;
        this.margin = margin;
        this.attributes = attributes;
        this.revision = revision;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getLimit() {
        return limit;
    }

    public double getMargin() {
        return margin;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public PolicyBreachQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachQuotaStatus status) {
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

    public boolean canMoveTo(PolicyBreachQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PolicyBreachQuotaStatus.SUSPENDED || next == PolicyBreachQuotaStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double effectiveValue() {
        return Math.round(principal * margin * 100.0) / 100.0;
    }

    public PolicyBreachQuota copy() {
        return new PolicyBreachQuota(
                code,
                title,
                principal,
                name,
                costCenter,
                limit,
                margin,
                attributes,
                revision,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
