package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A primary covenant audit as the covenant team keeps it. */
public final class PrimaryCovenantAudit {
    private final String code;
    private String label;
    private int version;
    private final Map<String, String> attributes;
    private final boolean pinned;
    private String description;
    private PrimaryCovenantAuditStatus status;

    public PrimaryCovenantAudit(
            String code,
            String label,
            int version,
            Map<String, String> attributes,
            boolean pinned,
            String description,
            PrimaryCovenantAuditStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.attributes = attributes;
        this.pinned = pinned;
        this.description = description;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public PrimaryCovenantAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCovenantAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryCovenantAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimaryCovenantAuditStatus.GRANTED || next == PrimaryCovenantAuditStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PrimaryCovenantAuditStatus.REVOKED || next == PrimaryCovenantAuditStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCovenantAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary covenant audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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
        return (double) version;
    }

    public PrimaryCovenantAudit copy() {
        return new PrimaryCovenantAudit(code, label, version, attributes, pinned, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
