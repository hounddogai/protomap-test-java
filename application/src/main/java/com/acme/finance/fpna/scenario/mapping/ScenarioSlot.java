package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One scenario slot, with what the planners need to act on it. */
public final class ScenarioSlot {
    private String code;
    private String name;
    private int version;
    private String currency;
    private final List<String> tags;
    private int quantity;
    private ScenarioSlotStatus status;

    public ScenarioSlot(
            String code,
            String name,
            int version,
            String currency,
            List<String> tags,
            int quantity,
            ScenarioSlotStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.currency = currency;
        this.tags = tags;
        this.quantity = quantity;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ScenarioSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioSlotStatus status) {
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

    public boolean canMoveTo(ScenarioSlotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScenarioSlotStatus.SUSPENDED || next == ScenarioSlotStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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
                return next == ScenarioSlotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round((double) version * (double) quantity * 100.0) / 100.0;
    }

    public ScenarioSlot copy() {
        return new ScenarioSlot(code, name, version, currency, tags, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
