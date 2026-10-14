package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.text.Text;

/** A default capital call slot. Its code is unique within a tenant. */
public final class DefaultCapitalCallSlot {
    private final String code;
    private final String title;
    private final String glAccount;
    private int revision;
    private final String label;
    private int updatedAt;
    private DefaultCapitalCallSlotStatus status;

    public DefaultCapitalCallSlot(
            String code,
            String title,
            String glAccount,
            int revision,
            String label,
            int updatedAt,
            DefaultCapitalCallSlotStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.revision = revision;
        this.label = label;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLabel() {
        return label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public DefaultCapitalCallSlotStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCapitalCallSlotStatus status) {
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

    public boolean canMoveTo(DefaultCapitalCallSlotStatus next) {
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
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DefaultCapitalCallSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default capital call slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) revision + (double) updatedAt) * 100.0) / 100.0;
    }

    public DefaultCapitalCallSlot copy() {
        return new DefaultCapitalCallSlot(code, title, glAccount, revision, label, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
