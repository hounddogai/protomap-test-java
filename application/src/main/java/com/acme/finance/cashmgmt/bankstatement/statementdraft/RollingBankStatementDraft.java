package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import com.acme.finance.kit.text.Text;

/** A rolling bank statement draft. Its code is unique within a tenant. */
public final class RollingBankStatementDraft {
    private String code;
    private String name;
    private String notes;
    private String channel;
    private int version;
    private int startsAt;
    private int valueDate;
    private RollingBankStatementDraftStatus status;

    public RollingBankStatementDraft(
            String code,
            String name,
            String notes,
            String channel,
            int version,
            int startsAt,
            int valueDate,
            RollingBankStatementDraftStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.channel = channel;
        this.version = version;
        this.startsAt = startsAt;
        this.valueDate = valueDate;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public RollingBankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RollingBankStatementDraftStatus status) {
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

    public boolean canMoveTo(RollingBankStatementDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingBankStatementDraftStatus.ACTIVE;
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
                return next == RollingBankStatementDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RollingBankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling bank statement draft", code);
    }

    public double projectedTotal() {
        return Math.round((double) version * (double) valueDate * 100.0) / 100.0;
    }

    public RollingBankStatementDraft copy() {
        return new RollingBankStatementDraft(code, name, notes, channel, version, startsAt, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
