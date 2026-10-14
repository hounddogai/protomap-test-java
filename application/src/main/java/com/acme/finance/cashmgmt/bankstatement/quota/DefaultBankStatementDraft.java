package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A default bank statement draft as the bank statement team keeps it. */
public final class DefaultBankStatementDraft {
    private String code;
    private final String name;
    private final List<String> tags;
    private String glAccount;
    private final double rate;
    private DefaultBankStatementDraftStatus status;

    public DefaultBankStatementDraft(
            String code,
            String name,
            List<String> tags,
            String glAccount,
            double rate,
            DefaultBankStatementDraftStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.glAccount = glAccount;
        this.rate = rate;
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

    public List<String> getTags() {
        return tags;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getRate() {
        return rate;
    }

    public DefaultBankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultBankStatementDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultBankStatementDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == DefaultBankStatementDraftStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == DefaultBankStatementDraftStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultBankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return rate;
    }

    public DefaultBankStatementDraft copy() {
        return new DefaultBankStatementDraft(code, name, tags, glAccount, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
