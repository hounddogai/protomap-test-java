package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One manual bank statement group, with what the planners need to act on it. */
public final class ManualBankStatementGroup {
    private String code;
    private String name;
    private final boolean pinned;
    private final Map<String, String> attributes;
    private final int valueDate;
    private final int windowDays;
    private double ratio;
    private ManualBankStatementGroupStatus status;

    public ManualBankStatementGroup(
            String code,
            String name,
            boolean pinned,
            Map<String, String> attributes,
            int valueDate,
            int windowDays,
            double ratio,
            ManualBankStatementGroupStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.attributes = attributes;
        this.valueDate = valueDate;
        this.windowDays = windowDays;
        this.ratio = ratio;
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

    public boolean isPinned() {
        return pinned;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public ManualBankStatementGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualBankStatementGroupStatus status) {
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

    public boolean canMoveTo(ManualBankStatementGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualBankStatementGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual bank statement group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double weightedValue() {
        return Math.round((double) windowDays * (double) valueDate * 100.0) / 100.0;
    }

    public ManualBankStatementGroup copy() {
        return new ManualBankStatementGroup(code, name, pinned, attributes, valueDate, windowDays, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
