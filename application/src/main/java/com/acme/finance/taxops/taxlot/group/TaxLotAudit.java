package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.text.Text;

/** A tax lot audit. Its code is unique within a tenant. */
public final class TaxLotAudit {
    private String code;
    private final String name;
    private final String summary;
    private int createdAt;
    private final boolean archived;
    private final double principal;
    private TaxLotAuditStatus status;

    public TaxLotAudit(
            String code,
            String name,
            String summary,
            int createdAt,
            boolean archived,
            double principal,
            TaxLotAuditStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.createdAt = createdAt;
        this.archived = archived;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getPrincipal() {
        return principal;
    }

    public TaxLotAuditStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotAuditStatus status) {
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

    public boolean canMoveTo(TaxLotAuditStatus next) {
        switch (status) {
            case NEW -> {
                return next == TaxLotAuditStatus.DONE || next == TaxLotAuditStatus.FAILED;
            }
            case QUEUED -> {
                return next == TaxLotAuditStatus.RUNNING || next == TaxLotAuditStatus.FAILED;
            }
            case RUNNING -> {
                return next == TaxLotAuditStatus.DONE || next == TaxLotAuditStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot audit", code);
    }

    public double effectiveTotal() {
        return Math.round((principal + (double) createdAt) * 100.0) / 100.0;
    }

    public TaxLotAudit copy() {
        return new TaxLotAudit(code, name, summary, createdAt, archived, principal, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
