package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;

/** A legacy pool manifest as the pool team keeps it. */
public final class LegacyPoolManifest {
    private String code;
    private final String label;
    private final String entityCode;
    private int attempts;
    private final String counterparty;
    private final String ledgerCode;
    private int quantity;
    private int limit;
    private final String locale;
    private LegacyPoolManifestStatus status;

    public LegacyPoolManifest(
            String code,
            String label,
            String entityCode,
            int attempts,
            String counterparty,
            String ledgerCode,
            int quantity,
            int limit,
            String locale,
            LegacyPoolManifestStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.attempts = attempts;
        this.counterparty = counterparty;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.limit = limit;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getLocale() {
        return locale;
    }

    public LegacyPoolManifestStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPoolManifestStatus status) {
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

    public boolean canMoveTo(LegacyPoolManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LegacyPoolManifestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyPoolManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy pool manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) attempts - (double) quantity) * 100.0) / 100.0;
    }

    public LegacyPoolManifest copy() {
        return new LegacyPoolManifest(
                code,
                label,
                entityCode,
                attempts,
                counterparty,
                ledgerCode,
                quantity,
                limit,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
