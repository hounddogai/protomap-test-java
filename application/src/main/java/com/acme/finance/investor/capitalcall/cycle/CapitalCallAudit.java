package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A capital call audit. Its code is unique within a tenant. */
public final class CapitalCallAudit {
    private final String code;
    private String label;
    private final String country;
    private int createdAt;
    private String counterparty;
    private final Map<String, String> attributes;
    private final int expiresAt;
    private CapitalCallAuditStatus status;

    public CapitalCallAudit(
            String code,
            String label,
            String country,
            int createdAt,
            String counterparty,
            Map<String, String> attributes,
            int expiresAt,
            CapitalCallAuditStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
        this.attributes = attributes;
        this.expiresAt = expiresAt;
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

    public String getCountry() {
        return country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public CapitalCallAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallAuditStatus status) {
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

    public boolean canMoveTo(CapitalCallAuditStatus next) {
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
                return next == CapitalCallAuditStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == CapitalCallAuditStatus.COMPLETED || next == CapitalCallAuditStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == CapitalCallAuditStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capital call audit", code);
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
        return Math.round(((double) createdAt + (double) expiresAt) * 100.0) / 100.0;
    }

    public CapitalCallAudit copy() {
        return new CapitalCallAudit(code, label, country, createdAt, counterparty, attributes, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
